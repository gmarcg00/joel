# -*- coding: utf-8 -*-

from odoo import models, fields, api


class trainer(models.Model):
    _name = 'red_gimnasios.trainer'
    _description = 'red_gimnasios.trainer'
    _sql_constaints = [
        ('unique_name','unique(id_card)','El id debe ser unico')
    ]

    name = fields.Char()
    id_card = fields.Char()

    member_ids = fields.Many2many(
        'red_gimnasios.member',
        string = 'Members'
    )