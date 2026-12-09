# -*- coding: utf-8 -*-

from odoo import models, fields, api


class libro(models.Model):
    _name = 'biblioteca.libro'
    _description = 'biblioteca.libro'

    name = fields.Char()
    autor = fields.Char()
    isbn = fields.Char(required=True)
    disponible = fields.Boolean()

    prestamo_id = fields.One2many(
        comodel_name='biblioteca.prestamo',
        inverse_name='libro_id',
        string='prestamos'
    )