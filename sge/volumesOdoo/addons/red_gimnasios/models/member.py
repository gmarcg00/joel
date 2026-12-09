# -*- coding: utf-8 -*-

from odoo import models, fields, api


class member(models.Model):
    _name = 'red_gimnasios.member'
    _description = 'red_gimnasios.member'
    _sql_constaints = [
        ('unique_name','unique(member_number)','El numero debe ser unico')
    ]

    name = fields.Char()
    member_number = fields.Integer()
    membership_type = fields.Selection(selection=[('basica','Basica'),('premium','Premium'),('vip','Vip')])
    birth_date = fields.Date()

    gym_id = fields.Many2one(
        'red_gimnasios.gym',
    )

    trainers_ids = fields.Many2many(
        'red_gimnasios.trainer',
        string = 'Trainers'
    )