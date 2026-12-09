# -*- coding: utf-8 -*-

# from odoo import models, fields, api


# class red_gimnasios(models.Model):
#     _name = 'red_gimnasios.red_gimnasios'
#     _description = 'red_gimnasios.red_gimnasios'

#     name = fields.Char()
#     value = fields.Integer()
#     value2 = fields.Float(compute="_value_pc", store=True)
#     description = fields.Text()
#
#     @api.depends('value')
#     def _value_pc(self):
#         for record in self:
#             record.value2 = float(record.value) / 100
